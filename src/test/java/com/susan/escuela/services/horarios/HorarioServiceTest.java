package com.susan.escuela.services.horarios;

import com.susan.escuela.dto.Horario.HorarioRequest;
import com.susan.escuela.dto.Horario.HorarioResponse;
import com.susan.escuela.entities.*;
import com.susan.escuela.enums.DiaSemana;
import com.susan.escuela.exceptions.ConflictoException;
import com.susan.escuela.exceptions.DatoInvalidoException;
import com.susan.escuela.exceptions.RecursoNoEncontradoException;
import com.susan.escuela.mappers.HorarioMapper;
import com.susan.escuela.repositories.GrupoRepository;
import com.susan.escuela.repositories.HorarioRepository;
import com.susan.escuela.services.Horario.HorarioServiceImpl;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class HorarioServiceTest {
    @Mock HorarioRepository horarioRepository;
    @Mock GrupoRepository grupoRepository;
    @Mock HorarioMapper horarioMapper;
    @InjectMocks HorarioServiceImpl horarioService;

    @BeforeEach
    void configurarMapperRealParaConstruirEntidad() {
        HorarioMapper mapperReal = new HorarioMapper();
        lenient().when(horarioMapper.requestAEntidad(any(HorarioRequest.class)))
                .thenAnswer(invocation -> mapperReal.requestAEntidad(invocation.getArgument(0)));
        lenient().when(horarioMapper.requestAEntidad(any(HorarioRequest.class), any(Grupo.class)))
                .thenAnswer(invocation -> mapperReal.requestAEntidad(
                        invocation.getArgument(0), invocation.getArgument(1)));
    }

    @Test void registrar_horaInicioMayorAHoraFin_lanzaDatoInvalidoException() {
        // Arrange
        when(grupoRepository.findById(1L)).thenReturn(Optional.of(grupo("2026-01")));
        HorarioRequest request = new HorarioRequest(1L, "Lunes", "10:00", "08:00");
        // Act
        // Assert
        assertThrows(DatoInvalidoException.class, () -> horarioService.registrar(request));
        verify(horarioRepository, never()).saveAndFlush(any(Horario.class));
    }

    @Test void actualizar_horaInicioMayorAHoraFin_lanzaDatoInvalidoException() {
        // Arrange
        Grupo grupo = grupo("2026-01");
        when(horarioRepository.findById(5L)).thenReturn(Optional.of(Horario.builder().id(5L).grupo(grupo).diaSemana(DiaSemana.LUNES).horaInicio("08:00").horaFin("09:00").build()));
        when(grupoRepository.findById(1L)).thenReturn(Optional.of(grupo));
        HorarioRequest request = new HorarioRequest(1L, "Lunes", "10:00", "08:00");
        // Act
        // Assert
        assertThrows(DatoInvalidoException.class, () -> horarioService.actualizar(request, 5L));
        verify(horarioRepository, never()).saveAndFlush(any(Horario.class));
    }

    @Test void registrar_aulaOcupadaPorOtroGrupo_lanzaConflictoException() {
        // Arrange
        when(grupoRepository.findById(1L)).thenReturn(Optional.of(grupo("2026-01")));
        when(horarioRepository.existsByGrupo_IdAndDiaSemanaAndHoraInicioLessThanAndHoraFinGreaterThan(1L, DiaSemana.LUNES, "10:00", "08:00")).thenReturn(false);
        when(horarioRepository.existsByGrupo_Aula_IdAndGrupo_PeriodoAndDiaSemanaAndHoraInicioLessThanAndHoraFinGreaterThan(9L, "2026-01", DiaSemana.LUNES, "10:00", "08:00")).thenReturn(true);
        // Act
        // Assert
        assertThrows(ConflictoException.class, () -> horarioService.registrar(new HorarioRequest(1L, "Lunes", "08:00", "10:00")));
        verify(horarioRepository, never()).saveAndFlush(any(Horario.class));
    }

    @Test void actualizar_aulaOcupadaPorOtroGrupo_lanzaConflictoException() {
        // Arrange
        Grupo grupo = grupo("2026-01");
        when(horarioRepository.findById(5L)).thenReturn(Optional.of(Horario.builder().id(5L).grupo(grupo).diaSemana(DiaSemana.LUNES).horaInicio("08:00").horaFin("10:00").build()));
        when(grupoRepository.findById(1L)).thenReturn(Optional.of(grupo));
        when(horarioRepository.existsByGrupo_IdAndDiaSemanaAndHoraInicioLessThanAndHoraFinGreaterThanAndIdNot(1L, DiaSemana.LUNES, "10:00", "08:00", 5L)).thenReturn(false);
        when(horarioRepository.existsByGrupo_Aula_IdAndGrupo_PeriodoAndDiaSemanaAndHoraInicioLessThanAndHoraFinGreaterThanAndIdNot(9L, "2026-01", DiaSemana.LUNES, "10:00", "08:00", 5L)).thenReturn(true);
        // Act
        // Assert
        assertThrows(ConflictoException.class, () -> horarioService.actualizar(new HorarioRequest(1L, "Lunes", "08:00", "10:00"), 5L));
        verify(horarioRepository, never()).saveAndFlush(any(Horario.class));
    }

    @Test void registrar_mismoGrupoDatosIgualesExceptoPeriodo_registraExitosamente() {
        // Arrange
        when(grupoRepository.findById(1L)).thenReturn(Optional.of(grupo("2026-02")));
        when(horarioRepository.existsByGrupo_IdAndDiaSemanaAndHoraInicioLessThanAndHoraFinGreaterThan(1L, DiaSemana.LUNES, "10:00", "08:00")).thenReturn(false);
        when(horarioRepository.existsByGrupo_Aula_IdAndGrupo_PeriodoAndDiaSemanaAndHoraInicioLessThanAndHoraFinGreaterThan(9L, "2026-02", DiaSemana.LUNES, "10:00", "08:00")).thenReturn(false);
        when(horarioRepository.saveAndFlush(any(Horario.class))).thenAnswer(invocation -> invocation.getArgument(0));
        when(horarioMapper.entidadAResponse(any(Horario.class))).thenReturn(mock(HorarioResponse.class));
        // Act
        horarioService.registrar(new HorarioRequest(1L, "Lunes", "08:00", "10:00"));
        // Assert
        verify(horarioRepository).saveAndFlush(any(Horario.class));
    }

    @Test void actualizar_mismoGrupoDatosIgualesExceptoPeriodo_actualizaExitosamente() {
        // Arrange
        Grupo grupo = grupo("2026-02");
        when(horarioRepository.findById(5L)).thenReturn(Optional.of(Horario.builder().id(5L).grupo(grupo).diaSemana(DiaSemana.LUNES).horaInicio("08:00").horaFin("10:00").build()));
        when(grupoRepository.findById(1L)).thenReturn(Optional.of(grupo));
        when(horarioRepository.existsByGrupo_IdAndDiaSemanaAndHoraInicioLessThanAndHoraFinGreaterThanAndIdNot(1L, DiaSemana.LUNES, "10:00", "08:00", 5L)).thenReturn(false);
        when(horarioRepository.existsByGrupo_Aula_IdAndGrupo_PeriodoAndDiaSemanaAndHoraInicioLessThanAndHoraFinGreaterThanAndIdNot(9L, "2026-02", DiaSemana.LUNES, "10:00", "08:00", 5L)).thenReturn(false);
        when(horarioRepository.saveAndFlush(any(Horario.class))).thenAnswer(invocation -> invocation.getArgument(0));
        when(horarioMapper.entidadAResponse(any(Horario.class))).thenReturn(mock(HorarioResponse.class));
        // Act
        horarioService.actualizar(new HorarioRequest(1L, "Lunes", "08:00", "10:00"), 5L);
        // Assert
        verify(horarioRepository).saveAndFlush(any(Horario.class));
    }

    @Test void obtenerPorId_idInexistente_lanzaRecursoNoEncontradoException() {
        // Arrange
        when(horarioRepository.findById(404L)).thenReturn(Optional.empty());
        // Act
        org.junit.jupiter.api.function.Executable accion = () -> horarioService.obtenerPorId(404L);
        // Assert
        assertThrows(RecursoNoEncontradoException.class, accion);
        verifyNoInteractions(horarioMapper);
    }

    @Test void listar_conHorarios_retornaLista() {
        // Arrange
        when(horarioRepository.findAll()).thenReturn(java.util.List.of(Horario.builder().build()));
        when(horarioMapper.entidadAResponse(any(Horario.class))).thenReturn(mock(HorarioResponse.class));
        // Act
        var resultado = horarioService.listar();
        // Assert
        assertEquals(1, resultado.size());
    }

    private Grupo grupo(String periodo) {
        return Grupo.builder().id(1L).periodo(periodo).curso(Curso.builder().id(2L).build())
                .maestro(Maestro.builder().id(3L).build()).aula(Aula.builder().id(9L).build()).build();
    }
}

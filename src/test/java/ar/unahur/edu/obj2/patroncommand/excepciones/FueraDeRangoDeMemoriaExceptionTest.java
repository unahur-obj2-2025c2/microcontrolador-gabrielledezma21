package ar.unahur.edu.obj2.patroncommand.excepciones;

import static org.junit.jupiter.api.Assertions.assertThrows;
import org.junit.jupiter.api.Test;

import ar.unahur.edu.obj2.patroncommand.invoker.Programa;
import ar.unahur.edu.obj2.patroncommand.microcontrolador.Microcontrolador;
import ar.unahur.edu.obj2.patroncommand.microcontrolador.Programable;
import ar.unahur.edu.obj2.patroncommand.operaciones.Str;

public class FueraDeRangoDeMemoriaExceptionTest {
    private Programa p = new Programa();
    private Programable micro = new Microcontrolador();

    @Test
    void validarExcepcionDireccionEnMemoriaInferior() {
        p.agregarOperacion(new Str(-15));
        assertThrows(FueraDeRangoDeMemoriaException.class,
                () -> {
                    p.ejecutar(micro);
                });
    }

    @Test
    void validarExcepcionDireccionEnMemoriaSuperior() {
        p.agregarOperacion(new Str(1500));
        assertThrows(FueraDeRangoDeMemoriaException.class,
                () -> {
                    p.ejecutar(micro);
                });
    }
}

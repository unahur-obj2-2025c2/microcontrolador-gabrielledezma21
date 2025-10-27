package ar.unahur.edu.obj2.patroncommand.invoker;

import java.util.ArrayList;
import java.util.List;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import ar.unahur.edu.obj2.patroncommand.microcontrolador.Microcontrolador;
import ar.unahur.edu.obj2.patroncommand.microcontrolador.Programable;
import ar.unahur.edu.obj2.patroncommand.operaciones.Add;
import ar.unahur.edu.obj2.patroncommand.operaciones.Lod;
import ar.unahur.edu.obj2.patroncommand.operaciones.Lodv;
import ar.unahur.edu.obj2.patroncommand.operaciones.Nop;
import ar.unahur.edu.obj2.patroncommand.operaciones.Operable;
import ar.unahur.edu.obj2.patroncommand.operaciones.Str;
import ar.unahur.edu.obj2.patroncommand.operaciones.Swap;

public class ProgramaTest {

    private Programa p = new Programa();
    private Programable micro = new Microcontrolador();

    @BeforeEach()
    void setUp(){
        p.vaciarLista();
        p.resetearMicro(micro);
    }

    @Test
    void avanzar3PosicionesElProgramCounter(){
        List<Operable> ops = new ArrayList<>();
        for (int i = 0; i < 3; i++) {
            ops.add(new Nop());
        }

        p.agregarOperaciones(ops);

        p.ejecutar(micro);

        assertEquals(3, micro.getProgramCounter());
    }

    @Test
    void sumar20Mas17YObtener37EnAcumuladorA(){
        p.agregarOperacion(new Lodv(20)); //carga 20 en acumulador a mientras b es 0
        p.agregarOperacion(new Swap()); // invierte los valores, a = 0 y b = 20
        p.agregarOperacion(new Lodv(17)); // carga 17 en a
        p.agregarOperacion(new Add()); // suma los valores y guarda el resultado en a y coloca el valor 0 en b

        p.ejecutar(micro);

        assertEquals(37, micro.getAcumuladorA());
        assertEquals(0, micro.getAcumuladorB());
        assertEquals(4, micro.getProgramCounter());
    }

    @Test
    void sumar2Mas8Mas5EnAcumuladorA(){
        p.agregarOperacion(new Lodv(2)); //carga 2 en a
        p.agregarOperacion(new Str(0)); //guarda en la posicion 0 el 2 
        p.agregarOperacion(new Lodv(8)); // carga 8 en a

        p.agregarOperacion(new Swap()); //invierte el a y el b y quedan 0 en a y 8 en b
        p.agregarOperacion(new Lodv(5)); // carga 5 en a
        p.agregarOperacion(new Add()); //suma los valores y queda el resultado en a y 0 en b

        p.agregarOperacion(new Swap()); // invierte a y b, que 0 en a y el resultado de la primer suma en b
        p.agregarOperacion(new Lod(0)); // carga 2n el valor en la posicion de memoria 0, es decir el valor 2
        p.agregarOperacion(new Add()); // suma 2 + la suma de 8 + 5, guarda el resultado en a y 0 en b

        p.ejecutar(micro);

        assertEquals(15, micro.getAcumuladorA());
        assertEquals(0, micro.getAcumuladorB());
    }

    @Test
    void deshacerUltimaOperacion(){
        Integer valorInicial = micro.getAcumuladorA();
        p.agregarOperacion(new Lodv(3)); // carga 3 en 
        p.ejecutar(micro);
        Integer valorAlEjecutar = micro.getAcumuladorA();

        assertNotEquals(valorInicial, valorAlEjecutar);

        p.deshacerUltimaOperacion(micro);
        Integer valorAlDeshacer = micro.getAcumuladorA();

        assertEquals(valorInicial, valorAlDeshacer);
    }

    @Test
    void noPuedeDeshacerUltimaOperacionSiNoHayNadaQueDeshacer(){
        assertThrows(IllegalStateException.class,
        () -> {
            p.deshacerUltimaOperacion(micro);
        });
    }
}

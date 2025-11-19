package tp4;

public class TestEmpleado {
    public static void main(String[] args) {

        // Instancias usando el constructor completo
        Empleado e1 = new Empleado(1, "Dante Kein", "Desarrollador", 250000);
        Empleado e2 = new Empleado(2, "Juliana Balboa", "Soporte Técnico", 220000);

        // Instancias usando el constructor reducido
        Empleado e3 = new Empleado("Aguirre José", "Analista");
        Empleado e4 = new Empleado("Esteban López", "Operator");

        // Actualizaciones de salario
        e1.actualizarSalario(10);      // +10%
        e3.actualizarSalario(15000);   // +$15000

        // Impresiones
        System.out.println(e1);
        System.out.println(e2);
        System.out.println(e3);
        System.out.println(e4);

        // Total de empleados creados
        System.out.println("Total de empleados: " + Empleado.mostrarTotalEmpleados());
    }
}


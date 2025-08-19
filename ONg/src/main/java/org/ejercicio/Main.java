package org.ejercicio;

import org.ejercicio.dto.AsignarDonacionIN;
import org.ejercicio.dto.RecaudadoPorCategoriaYEstadoOUT;
import org.ejercicio.dto.RecaudadoPorTipoOUT;
import org.ejercicio.dto.RegistrarDonacionIN;
import org.ejercicio.enums.DonorTypes;
import org.ejercicio.services.Logica;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.List;
import java.util.Scanner;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    private static Scanner scanner = new Scanner(System.in);
    private  static Logica logica = Logica.getInstance();
    public static void main(String[] args) {
        boolean continuar = true;

        while (continuar){
            System.out.println("Ingrese la opcion que desea realizar:");
            System.out.println("1. Registrar una nueva donacion.");
            System.out.println("2. Asignar una donacion.");
            System.out.println("3. Obtener el total recaudado por tipo de donante.");
            System.out.println("4. Obtener el total recaudado por categoria y estado.");
            System.out.println("5. Finalizar la ejecucion");

            int opcion = Integer.parseInt(scanner.nextLine());

            switch (opcion){
                case 1 -> registrarDonacion();
                case 2 -> asignarDonacion();
                case 3 -> recaudadoPorTipo();
                case 4 -> recaudadoPorCategoriaYEstado();
                case 5 -> continuar = false;
                default -> System.out.println("Opcion invalida");
            }
        }
    }

    private static void registrarDonacion(){
        RegistrarDonacionIN dto = new RegistrarDonacionIN();
        System.out.println("Ingrese el nombre del donante:");
        dto.setNombre(scanner.nextLine());

        System.out.println("Ingrese el tipo de donante");
        dto.setTipoDonante(DonorTypes.valueOf(scanner.nextLine()));

        System.out.println("Ingrese el monto a donar:");
        long monto = Long.parseLong(scanner.nextLine());
        dto.setMonto(new BigDecimal(monto));

        System.out.println("Ingrese la fecha de donacion:");
        dto.setFechaDonacion(LocalDate.parse(scanner.nextLine()).atStartOfDay());

        System.out.println("ingrese la categoria de la donacion:");
        dto.setCategoria(scanner.nextLine());

        boolean result = logica.registrarDonacion(dto);
        if(result){
            System.out.println("Donacion registrada exitosamente");
        }
        else {
            System.out.println("No se pudo registrar la donacion");
        }
    }

    private static void asignarDonacion (){
        AsignarDonacionIN dto = new AsignarDonacionIN();

        System.out.println("Ingrese el id de la donacion:");
        dto.setIdDonacion(Long.parseLong(scanner.nextLine()));

        System.out.println("Ingrese la fecha de asignacion:");
        dto.setFechaAsignacion(LocalDate.parse(scanner.nextLine()).atStartOfDay());

        System.out.println("Ingrese las notas administrativas:");
        dto.setNotes(scanner.nextLine());

        boolean result = logica.asignarDonacion(dto);

        if(result){
            System.out.println("Donacion registrada exitosamente");
        }
        else {
            System.out.println("No se pudo registrar la donacion");
        }
    }

    private static void recaudadoPorTipo(){
        List<RecaudadoPorTipoOUT> results = logica.recaudadoPorTipo();
        for(RecaudadoPorTipoOUT result : results) {
            System.out.println("Tipo de donante: " + result.getTipoDonante());
            System.out.println("Cantidad de donaciones: " + result.getDonaciones());
            System.out.println("Monto total: " + result.getMontoTotal());
            System.out.println("----------------------");
        }
    }

    private static void recaudadoPorCategoriaYEstado(){
        List<RecaudadoPorCategoriaYEstadoOUT> results = logica.recaudadoPorCategoriaYEstado();

        for (RecaudadoPorCategoriaYEstadoOUT result : results){
            System.out.println("Categoria: " + result.getCategoria());
            System.out.println("Recibidas: " + result.getContadorRecibido());
            System.out.println("Asignadas: " + result.getContadorAssignado());
            System.out.println("Monto total: " + result.getMontoTotal());
            System.out.println("---------------");
        }
    }
}
/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package contadorelectrico;

import dao.ElectrodomesticoDAO;
import dao.TarifaDAO;
import dao.UsuarioDAO;
import java.util.List;
import modelo.Electrodomestico;
import modelo.Tarifa;
import modelo.Usuario;
import servicio.CalculadoraConsumo;

public class ContadorElectrico {

    public static void main(String[] args) {
        UsuarioDAO usuarioDAO = new UsuarioDAO();
        ElectrodomesticoDAO eqDAO = new ElectrodomesticoDAO();
        TarifaDAO tarifaDAO = new TarifaDAO();
        CalculadoraConsumo calc = new CalculadoraConsumo();

        Usuario user = usuarioDAO.autenticar("usuario@energia.com", "123456");
        if (user == null) {
            System.out.println("Error: no se pudo autenticar el usuario demo.");
            return;
        }

        List<Electrodomestico> equipos = eqDAO.listarPorUsuario(user.getId());
        List<Tarifa> tarifas = tarifaDAO.listarTodas();

        double kwhMensual = calc.calcularConsumoMensualTotal(equipos);
        double costo = calc.calcularCostoEscalonado(kwhMensual, tarifas);
        String estado = calc.evaluarEstadoPresupuesto(costo, user.getPresupuestoMensual());

        System.out.println("Usuario: " + user.getNombre() + " | Equipos: " + equipos.size());
        System.out.printf("Consumo mensual estimado: %.2f kWh%n", kwhMensual);
        System.out.printf("Costo estimado: RD$ %.2f | Estado: %s%n%n", costo, estado);
        System.out.println(calc.generarDesgloseTarifa(kwhMensual, tarifas));
    }
}
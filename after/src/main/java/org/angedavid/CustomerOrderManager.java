package org.angedavid;

import java.util.ArrayList;
import java.util.List;
import java.util.logging.Logger;

/**
 * Gestiona el registro de clientes y órdenes y la generación de reportes.
 *
 * <p>Refactor de la clase original {@code CManager} aplicando principios de Clean Code:
 * nombres descriptivos, encapsulamiento, validación de entradas, logging en lugar de
 * {@code System.out} y eliminación de código duplicado.</p>
 */
public class CustomerOrderManager {

    private static final Logger LOGGER = Logger.getLogger(CustomerOrderManager.class.getName());

    private final List<String> customers;
    private final List<String> orders;

    public CustomerOrderManager() {
        this.customers = new ArrayList<>();
        this.orders = new ArrayList<>();
    }

    /** Registra un cliente validando que el nombre no sea nulo ni vacío. */
    public void addCustomer(final String customerName) {
        requireText(customerName, "El nombre del cliente");
        customers.add(customerName);
        LOGGER.info(() -> "Cliente agregado: " + customerName);
    }

    /** Registra una orden validando que el identificador no sea nulo ni vacío. */
    public void addOrder(final String orderId) {
        requireText(orderId, "El identificador de la orden");
        orders.add(orderId);
        LOGGER.info(() -> "Orden agregada: " + orderId);
    }

    /** Procesa las órdenes registradas, verificando antes que el cliente exista. */
    public void processOrdersForCustomer(final String customerName) {
        requireText(customerName, "El nombre del cliente");
        if (!customers.contains(customerName)) {
            throw new IllegalArgumentException("Cliente no registrado: " + customerName);
        }
        LOGGER.info(() -> "Procesando órdenes de: " + customerName);
        orders.forEach(order -> LOGGER.info(() -> "Procesando orden: " + order));
    }

    /** Genera el reporte completo de clientes y órdenes. */
    public void generateReport() {
        printSection("Reporte de Clientes", "Cliente", customers);
        printSection("Reporte de Órdenes", "Orden", orders);
    }

    /** Imprime una sección del reporte; centraliza el patrón antes duplicado 3 veces. */
    private void printSection(final String title, final String itemLabel, final List<String> items) {
        LOGGER.info(() -> title);
        items.forEach(item -> LOGGER.info(() -> itemLabel + ": " + item));
    }

    /** Validación común de entradas de texto. */
    private static void requireText(final String value, final String fieldName) {
        if (value == null || value.isBlank()) {
            throw new IllegalArgumentException(fieldName + " no puede ser nulo ni vacío.");
        }
    }

    /** Devuelve una copia inmutable de los clientes (protege la encapsulación). */
    public List<String> getCustomers() {
        return List.copyOf(customers);
    }

    /** Devuelve una copia inmutable de las órdenes (protege la encapsulación). */
    public List<String> getOrders() {
        return List.copyOf(orders);
    }

    public static void main(final String[] args) {
        final CustomerOrderManager manager = new CustomerOrderManager();
        manager.addCustomer("John Doe");
        manager.addCustomer("Jane Smith");
        manager.addOrder("Order1");
        manager.addOrder("Order2");
        manager.processOrdersForCustomer("John Doe");
        manager.generateReport();
    }
}

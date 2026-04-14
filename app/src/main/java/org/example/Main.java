package org.example;

import java.time.LocalDateTime;

import org.example.dao.ClientDaoImpl;
import org.example.dao.PlanetDaoImpl;
import org.example.dao.TicketDaoImpl;
import org.example.entity.Client;
import org.example.entity.Planet;
import org.example.entity.Ticket;
import org.example.service.ClientService;
import org.example.service.ClientServiceImpl;
import org.example.service.PlanetService;
import org.example.service.PlanetServiceImpl;
import org.example.service.TicketService;
import org.example.service.TicketServiceImpl;
import org.flywaydb.core.Flyway;

public class Main {

    public static void main(String[] args) {

        Flyway.configure()
                .dataSource("jdbc:h2:mem:testdb;DB_CLOSE_DELAY=-1", "sa", "")
                .load()
                .migrate();

        ClientService clientService = new ClientServiceImpl(new ClientDaoImpl());
        PlanetService planetService = new PlanetServiceImpl(new PlanetDaoImpl());
        TicketService ticketService = new TicketServiceImpl(new TicketDaoImpl());

        testClient(clientService);
        testPlanet(planetService);
        testTicket(ticketService, clientService, planetService);
    }

    private static void testClient(ClientService service) {
        System.out.println("=== CLIENT TEST ===");

        Long id = service.create("Test User");

        Client client = service.getById(id);
        System.out.println("Created client: " + client.getName());

        service.delete(id);

        System.out.println("Client deleted\n");
    }

    private static void testPlanet(PlanetService service) {
        System.out.println("=== PLANET TEST ===");

        Planet planet = new Planet();
        planet.setId("PLUTO");
        planet.setName("Pluto");

        try {
            service.create(planet);
        } catch (Exception e) {
            System.out.println("Planet already exists");
        }

        Planet saved = service.getById("PLUTO");
        System.out.println("Created planet: " + saved.getName());

        service.delete("PLUTO");

        System.out.println("Planet deleted\n");
    }

    private static void testTicket(
            TicketService ticketService,
            ClientService clientService,
            PlanetService planetService
    ) {
        System.out.println("=== TICKET TEST ===");

        Long clientId = clientService.create("Ticket User");
        Client client = clientService.getById(clientId);

        Planet earth = planetService.getById("EARTH");
        Planet mars = planetService.getById("MARS");

        earth = planetService.getById("EARTH");
        mars = planetService.getById("MARS");

        Ticket ticket = new Ticket();
        ticket.setCreatedAt(LocalDateTime.now());
        ticket.setClient(client);
        ticket.setFromPlanet(earth);
        ticket.setToPlanet(mars);

        ticketService.create(ticket);

        System.out.println("Ticket created with client: " + client.getName());

        ticketService.delete(ticket.getId());

        System.out.println("Ticket deleted\n");
    }
}
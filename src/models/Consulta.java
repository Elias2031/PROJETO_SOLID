package models;

import java.time.LocalDateTime;

public class Consulta {
    private Cliente cliente;
    private Animal animal;
    private Veterinario veterinario;
    private LocalDateTime dataHora;

    public Consulta(Cliente cliente, Animal animal, Veterinario veterinario, LocalDateTime dataHora) {
        this.cliente = cliente;
        this.animal = animal;
        this.veterinario = veterinario;
        this.dataHora = dataHora;
    }

    public Cliente getCliente() {
        return cliente;
    }

    public Animal getAnimal() {
        return animal;
    }

    public Veterinario getVeterinario() {
        return veterinario;
    }

    public LocalDateTime getDataHora() {
        return dataHora;
    }
}

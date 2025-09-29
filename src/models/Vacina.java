package models;

import java.time.LocalDate;

public class Vacina {
    private Animal animal;
    private String nomeVacina;
    private LocalDate dataAplicacao;

    public Vacina(Animal animal, String nomeVacina, LocalDate dataAplicacao) {
        this.animal = animal;
        this.nomeVacina = nomeVacina;
        this.dataAplicacao = dataAplicacao;
    }

    public Animal getAnimal() {
        return animal;
    }

    public String getNomeVacina() {
        return nomeVacina;
    }

    public LocalDate getDataAplicacao() {
        return dataAplicacao;
    }
}

import models.*;
import java.time.LocalDateTime;
import java.time.LocalDate;

public class Main {
    public static void main(String[] args) {
        Cliente cliente = new Cliente("Elias", "12345678900", "61-99999-9999", null);
        Animal animal = new Animal("Rex", "Cachorro", 3);
        Veterinario vet = new Veterinario("Dr. João", "CRM-1234");

        Consulta consulta = new Consulta(cliente, animal, vet, LocalDateTime.now());
        Atendimento atendimento = new Atendimento(consulta, "Animal saudável");
        Prescricao prescricao = new Prescricao(atendimento, "Vermífugo 1x ao mês");
        Vacina vacina = new Vacina(animal, "Raiva", LocalDate.now());
        Relatorio relatorio = new Relatorio("Financeiro", "Receita mensal R$ 5.000");

        System.out.println("Cliente: " + cliente.getNome());
        System.out.println("Animal: " + animal.getNome());
        System.out.println("Veterinário: " + vet.getNome());
        System.out.println("Consulta em: " + consulta.getDataHora());
        System.out.println("Prescrição: " + prescricao.getDescricao());
        System.out.println("Vacina: " + vacina.getNomeVacina());
        System.out.println("Relatório: " + relatorio.getConteudo());
    }
}

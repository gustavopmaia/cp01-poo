package br.com.fiapride.main;

import br.com.fiapride.model.Pessoa;
import br.com.fiapride.model.Veiculo;

public class SistemaPrincipal {
    public static void main(String[] args) {
        Pessoa pessoa1 = new Pessoa("Gustavo Maia", 18);
        Pessoa pessoa2 = new Pessoa("Joao Silva", 17);

        System.out.println("CASO 1: Sucesso com todas informações coerentes");
        Veiculo carro1 = new Veiculo(pessoa1, "AAA1234", 50.5);
        carro1.abastecer(50);
        System.out.println("Carro abastecido com 50 litros, totalizando: " + carro1.getGasolina() + "L");
        carro1.andar(50);
        System.out.println("Andou com o carro, gastando 50 litros, totalizando: " + carro1.getGasolina() + "L");
        System.out.println("CASO 1: Dono do veículo: " + carro1.getNomeDono() + " | Placa: " + carro1.getPlaca() + " | Gasolina: " + carro1.getGasolina());

        System.out.println("------------------------------------");

        System.out.println("CASO 2: Abastecimento com valor inválido e gasto na hora de andar inválido");
        Veiculo carro2 = new Veiculo(pessoa1, "BBB4567", 20);
        carro2.abastecer(-5);
        carro2.andar(30);
        carro2.andar(-20);
        System.out.println("CASO 2: Dono do veículo: " + carro2.getNomeDono() + " | Placa: " + carro2.getPlaca() + " | Gasolina: " + carro2.getGasolina());

        System.out.println("------------------------------------");

        System.out.println("CASO 3: Idade do condutor abaixo de 0, onde ele não pode abastecer nem andar com o carro. OBS: abastecer precisa andar com o carro até o posto então também não poderá realizar o abastecimento");
        Veiculo carro3 = new Veiculo(pessoa2, "CCC9012", 10);
        carro3.abastecer(10);
        carro3.andar(10);
        System.out.println("CASO 3: Dono do veículo: " + carro3.getNomeDono() + " | Placa: " + carro3.getPlaca() + " | Gasolina: " + carro3.getGasolina());

        System.out.println("------------------------------------");

        System.out.println("CASO 4: Cadastro de veículo com placa inválida (mais de 7 dígitos)");
        Veiculo carro4 = new Veiculo(pessoa1, "BBB45677", 20);
        }
}

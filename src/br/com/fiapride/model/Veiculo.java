package br.com.fiapride.model;

import br.com.fiapride.model.Pessoa;

public class Veiculo {
    private Pessoa dono;
    private String placa;
    private double gasolina;

    public Veiculo(Pessoa dono, String placa, double gasolina) {
        setDono(dono);
        setPlaca(placa);
        setGasolina(gasolina);
    }

    public void abastecer(double litros) {
        if(this.dono.getIdade() < 18) {
            System.out.println("Erro: o condutor deve ser maior de 18 anos");
            return;
        }

        if (litros <= 0) {
            System.out.println("Erro: a quantidade de litros a ser abastecida deve ser maior que 0.");
            return;
        }

        setGasolina(this.gasolina + litros);
    }

    public void andar(double litros) {
        if(this.dono.getIdade() < 18) {
            System.out.println("Erro: o condutor deve ser maior de 18 anos");
            return;
        }

        if (litros <= 0) {
            System.out.println("Erro: a quantidade de litros utilizada deve ser maior que 0.");
            return;
        }

        if(this.gasolina - litros < 0) {
            System.out.println("Erro: a quantidade de litros a ser utilizada não pode ser maior do que o combustível atual. Combustível atual: " + this.gasolina);
            return;
        }

        setGasolina(this.gasolina - litros);
    }

    public Pessoa getDono() {
        return dono;
    }

    public String getNomeDono() {
        return dono.getNome();
    }

    public void setDono(Pessoa dono) {
        this.dono = dono;
    }

    public String getPlaca() {
        return placa;
    }

    private void setPlaca(String placa) {
        if(placa.length() > 7) {
            System.out.println("Erro: a placa do carro não pode ter mais do que 7 digitos.");
            return;
        }

        this.placa = placa;
    }

    public double getGasolina() {
        return gasolina;
    }

    private void setGasolina(double litros) {
        if(litros <= 0) {
            System.out.println("Erro: a quantidade de combustível não pode ser menor que 0");
            return;
        }

        this.gasolina = litros;
    }
}

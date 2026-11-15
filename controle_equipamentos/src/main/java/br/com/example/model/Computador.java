package br.com.example.model;

public class Computador extends Equipamento {

    private int memoriaRam;

    public Computador(int patrimonio, String descricao, String laboratorio, String situacao, int memoriaRam) {
        super(patrimonio, descricao, laboratorio, situacao);
        this.memoriaRam = memoriaRam;
    }

    public int getMemoriaRAM() {
        return memoriaRam;
    }

    public void setMemoriaRAM(int memoriaRam) {
        this.memoriaRam = memoriaRam;
    }
}
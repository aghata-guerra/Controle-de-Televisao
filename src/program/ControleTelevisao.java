package program;

public class ControleTelevisao {

    private int idConsole;
    private String modelo;
    private int canalAtual;
    private boolean ligado;

    public ControleTelevisao(int idConsole, String modelo){
        this.idConsole = idConsole;
        this.modelo = modelo;
        this.ligado = false;
    }

    public int getIdConsole() {
        return idConsole;
    }

    public String getModelo() {
        return modelo;
    }

    public int getCanalAtual() {
        return canalAtual;
    }

    public boolean isLigado() {
        return ligado;
    }

    public boolean ligarDesligar(){
        ligado = !ligado;
        if (ligado) {
            canalAtual = 1;
        } else {
            canalAtual = 0;
        }
        return ligado;
    }
    public int avancaCanal(){

        if (ligado) {
            if (canalAtual == 5) {
                return canalAtual = 1;
            }
            else {
                ++canalAtual;
            }
                    }
        return canalAtual;

    }

    public int retornaCanal(){
        if (ligado) {
            if (canalAtual == 1) {
                return canalAtual = 5;
            }
            else {
                --this.canalAtual;
            }

        }
        return canalAtual;
    }
    public boolean irParaCanal(int canal){
        if (ligado && canal >= 1 && canal <= 5) {
            this.canalAtual = canal;
            return true;
        }
        return false;
    }


}

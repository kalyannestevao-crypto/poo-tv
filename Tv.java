package televisores;
import java.util.ArrayList;

public class Tv {
    private ArrayList<Canal> canais = new ArrayList<>();
    private int canalAtual;
    private int volume; 
    private boolean ligada;
    private int numeroCanais;

    public Tv() {
        this.canalAtual = 1;
        this.volume = 10;
        this.ligada = false;
        this.numeroCanais = 0;
    }

    public ArrayList<Canal> getCanais() {
    return canais;
    }
    public void setCanais(ArrayList<Canal> canais) {
        this.canais = canais;
    }
    public int getCanalAtual() {
        return canalAtual;
    }
    public void setCanalAtual(int canalAtual) {
        this.canalAtual = canalAtual;
    }
    public int getVolume() {
        return volume;
    }
    public void setVolume(int volume) {
        this.volume = volume;
    }
    public boolean getLigada() {
        return ligada;
    }
    public void setLigada(boolean ligada) {
        this.ligada = ligada;
    }
    public int getNumeroCanais() {
        return numeroCanais;
    }
    public void setNumeroCanais(int numeroCanais) {
        this.numeroCanais = numeroCanais;
    }


    public void adicionarCanal(Canal canal){
        this.canais.add(canal);
        this.numeroCanais++;
    }
    public void removerCanal(Canal canal){
        this.canais.remove(canal);
        this.numeroCanais--;
    }   

    public int encontrarCanal(int numero){
        for (int i = 0; i < canais.size(); i++){
            if (canais.get(i).getNumero() == numero) {
                return i;
            }
        }
        return -1;
    }

    public void imprimirCanais(){
        System.out.println("======== LISTA DE CANAIS ========");
        for (Canal canal : canais){
            System.out.println("Canal " + canal.getNumero() + ": " + canal.getNome());
        }
        System.out.println("=================================");
    }

    public void ligarDesligar() {
        if (this.ligada) {
            this.ligada = false;
            System.out.println("TV desligada.");
        } else {
            this.ligada = true;
            System.out.println("TV ligada.");
        }
    }

    public void aumentarVolume() {
        if (ligada && volume < 100) {
            volume++;
        }
    }
    public void diminuirVolume() {
        if (ligada && volume > 0) {
            volume--;
        }
    }

    public void proximoCanal() {
        if (ligada && canalAtual < numeroCanais) {
            canalAtual++;
        }
    }
    public void canalAnterior() {
        if (ligada && canalAtual > 1) {
            canalAtual--;
        }
    }
    public void escolherCanal(int numero) {
        if (ligada && encontrarCanal(numero) != -1) {
            canalAtual = numero;
        } else {
            System.out.println("Canal não encontrado!");
        }
    }
    public void mostrarInformacoes() {
        System.out.println("====== INFORMAÇÕES DA TV ======");
        System.out.println("Ligada: " + (ligada ? "Sim" : "Não"));
        System.out.println("Canal atual: " + canalAtual);
        System.out.println("Volume atual: " + volume);
        System.out.println("Total de canais: " + numeroCanais);
        System.out.println("================================");
    }
}

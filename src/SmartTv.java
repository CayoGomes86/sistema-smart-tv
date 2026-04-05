public class SmartTv {
    int canal;
    int volume;
    boolean ligada = false;
    String ligadaOuDesligada;


    public SmartTv(){
        this.canal = 1;
        this.volume = 25;
    }

    public void ligarTv(){
        ligada = true;
    }
    public void desligarTv(){
        ligada = false;
    }
    public void aumentarVolume(){
        volume ++;
    }
    public void diminuirVolume(){
        volume --;
    }
    public void aumentarCanal(){
        canal ++;
    }
    public void diminuirCanal(){
        canal --;
    }
    public int escolherCanal(int novoCanal){
        return canal = novoCanal;
    }
    public void estadoTv(){
        if(ligada == true){
            System.out.println("A SmartTv está ligada!");
            System.out.println("Canal: " + canal);
            System.out.println("Volume: " + volume);
        }else {
            System.out.println("A SmartTv está desligada!");
        }
        
        
    }

}

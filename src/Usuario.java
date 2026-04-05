public class Usuario {
    public static void main(String[] args) throws Exception {
        SmartTv minhaTv = new SmartTv();

        minhaTv.estadoTv();
        System.out.println("-------------------------");
        minhaTv.ligarTv();
        minhaTv.estadoTv();
        System.out.println("-------------------------");
        minhaTv.desligarTv();
        minhaTv.estadoTv();
        System.out.println("-------------------------");
        minhaTv.ligarTv();
        minhaTv.estadoTv();
        System.out.println("-------------------------");
        minhaTv.aumentarCanal();
        minhaTv.estadoTv();
        System.out.println("-------------------------");
        minhaTv.aumentarCanal();
        minhaTv.estadoTv();
        System.out.println("-------------------------");
        minhaTv.aumentarCanal();
        minhaTv.aumentarCanal();
        minhaTv.aumentarVolume();
        minhaTv.aumentarVolume();
        minhaTv.estadoTv();
        System.out.println("-------------------------");
        minhaTv.desligarTv();
        minhaTv.estadoTv();
        System.out.println("-------------------------");
        minhaTv.ligarTv();
        minhaTv.estadoTv();
        System.out.println("-------------------------");
        minhaTv.escolherCanal(7);
        minhaTv.estadoTv();
        System.out.println("-------------------------");
        minhaTv.desligarTv();
        minhaTv.estadoTv();
        System.out.println("-------------------------");
    }
}

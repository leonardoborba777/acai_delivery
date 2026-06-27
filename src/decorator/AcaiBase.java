package decorator;

public class AcaiBase implements Acai {

    @Override
    public String getDescricao() {
        return "Açaí 300ml";
    }

    @Override
    public double getPreco() {
        return 10.0;
    }
}
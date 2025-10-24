import java.util.ArrayList;

public interface RegistroRelatorio {
    public String gerarRelatorio(ArrayList<Projeto> projetos);
    public void formatarSaida(ArrayList<Projeto> projetos);

}

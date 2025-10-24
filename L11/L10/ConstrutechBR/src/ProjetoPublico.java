import java.time.LocalDate;
import java.time.Period;
import java.util.ArrayList;

public class ProjetoPublico extends Projeto {
    private LocalDate dataInicio;
    private LocalDate dataFim;


    public ProjetoPublico(LocalDate dataEntrada, String descricao, LocalDate dataInicio, LocalDate dataFim, Profissional profissional){
        super(dataEntrada, descricao, profissional);
        this.dataFim = dataFim;
        this.dataInicio = dataInicio;
    }

    public LocalDate getDataInicio() {
        return dataInicio;
    }
    public void setDataInicio(LocalDate dataInicio) {
        this.dataInicio = dataInicio;
    }

    public LocalDate getDataFim() {
        return dataFim;
    }
    public void setDataFim(LocalDate dataFim) {
        this.dataFim = dataFim;
    }
}

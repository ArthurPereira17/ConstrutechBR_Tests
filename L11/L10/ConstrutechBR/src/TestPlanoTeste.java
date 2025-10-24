import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.time.LocalDate;
import java.time.temporal.ChronoUnit;
import java.util.List;
import static org.junit.jupiter.api.Assertions.*;

public class TestPlanoTeste {
    private Profissional p1;
    private Sistema sistema;

    @BeforeEach
    void setUp(){
        sistema = new Sistema();
        p1 = new Profissional();
    }

    @Test
    public void testPROF_001(){
        Profissional p1 = new Profissional("João Silva","12345678900");

        assertEquals("12345678900",p1.getCpf());
        assertEquals("João Silva",p1.getNome());
    }

    @Test
    public void testPROF_002(){
        Profissional p1 = new Profissional("","");

        assertNull(p1.getCpf());
        assertEquals("",p1.getNome());
    }

    @Test
    public void testPROF_003(){
        Profissional p1 = new Profissional("Maria","11122233344");
        ProjetoPublico prjb1 = new ProjetoPublico(LocalDate.now(),"Projeto teste",LocalDate.now(),LocalDate.now().plusMonths(3),p1);
        sistema.addProfissional(p1);
        sistema.addProjeto(prjb1);
        sistema.associarProfissionalProjeto(p1,prjb1);

        assertEquals(1,prjb1.getProfissionais().size());
        assertTrue(prjb1.getProfissionais().contains(p1));
    }

    @Test
    public void PPUB_001(){
        LocalDate dataInicio = LocalDate.of(2023,1,1);
        LocalDate dataFim = LocalDate.of(2023,1,31);

        ProjetoPublico p = new ProjetoPublico(LocalDate.now(),"Projeto Público 101",dataInicio,dataFim,p1);
        long duracao = ChronoUnit.DAYS.between(dataInicio,dataFim);

        assertEquals(dataInicio,p.getDataInicio());
        assertEquals(dataFim,p.getDataFim());

        String resumo = "Projeto: " + p.getDescricao() + " |Duração: " + duracao + " dias";
        assertTrue(resumo.contains("30 dias"));
    }

    @Test
    public void testPPUB_002(){
        ProjetoPublico p = new ProjetoPublico(LocalDate.now(),"Projeto 102",LocalDate.now(),LocalDate.now().plusMonths(1),p1);

        Profissional prof1 = new Profissional("André","55566677789");

        p.addProfissional(prof1);
        assertEquals(2,p.getProfissionais().size());

        p.addProfissional(prof1);

        assertEquals(3,p.getProfissionais().size());
    }
    @Test
    public void testPRIV_001(){
        EmpreendimentoPrivado pv1 = new EmpreendimentoPrivado(LocalDate.now(),"Empreendimento 201",p1,"Urbano",150.5);

        assertEquals(150.5,pv1.getMetragemTerreno(),0.001);

        String resumo = pv1.getResumo();
        assertTrue(resumo.contains("Urbano"));
        assertTrue(resumo.contains("150.5"));
        assertTrue(resumo.contains("m²"));
    }

    @Test
    public void testPPRIV_002(){
        EmpreendimentoPrivado pv1 = new EmpreendimentoPrivado(LocalDate.now(),"Empreendimento Invalído",p1,"Urbano",-10.0);

        assertEquals(-10.0,pv1.getMetragemTerreno(),0.001);

        pv1.setMetragemTerreno(-50.0);
        assertEquals(-50.0,pv1.getMetragemTerreno(),0.001);
    }
}

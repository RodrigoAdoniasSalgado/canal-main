import java.util.ArrayList;

/**
 * Armazena os detalhes das inscrições em um canal
 * 
 * @author (seu nome)
 * @version (um número de versão ou uma data)
 */
public class Canal
{
    // Defina quaisquer atributos necessários aqui...
    private ArrayList<Inscricao> inscricoes;

    
    /**
     * Construtor de objetos da classe Canal
     */
    public Canal()
    {
        // Inicialize quaisquer atributos aqui ...
        inscricoes = new ArrayList<Inscricao>();
    }

    /**
     * Adiciona um novo incrito na lista de inscritos do canal.
     * @param inscricao O objeto inscricao a ser adicionado.
     */
    public boolean inscrever(Inscricao inscricao)
    {
        if(estaInscrito(inscricao.obterNome()))
        {
            return false;
        }
        else
        {
            inscricoes.add(inscricao);
            return true;
        }
        
    }

    /**
     * @return O número de inscritos (objetos Inscricao) no canal.
     */
    public int quantidadeDeInscritos()
    {
        return inscricoes.size();
    }
    
        /** 
     * Retorna quantos membros se inscreveram em um dado mês.
     * @param mes O mês que estamos interessados.
     * @return Quandos membros se inscreveram no mês.
     */
    public int inscritosNoMes(int mes) 
    {
        int contador = 0;
        if(mes < 1 || mes > 12)
        {   
            System.out.print("Error");
            return 0;
        }
        else
        {
            for(Inscricao i : inscricoes)
            {
                if(i.obterMes() == mes)
                {
                    contador++;
                }
            }
            return contador;
        }
    }
    
        /**
     * Retorna se o canal tem alguém inscrito com o nome passado.
     * @param nome O nome a ser procurado na lista de inscritos.
     * @return Retorna true se tem alguém inscrito com o nome passado,
     *         e false em caso contrário
     */
    private boolean estaInscrito(String nome)
    {
        for(Inscricao i : inscricoes)
        {
            if(i.obterNome().equals(nome))
            {
                return true;
            }
        }
        
        return false;
    }
        
}

package controller;

import pilhastring.PilhaString;

public class HistoricoController {

    public HistoricoController() {
        super();
    }

    public void inserir(PilhaString p, String site) throws Exception {
        if (site.startsWith("http://") && site.contains("www.") && site.contains(".")) {
            p.push(site);
        } else {
            throw new Exception("Endereço inválido");
        }
    }

    public String remover(PilhaString p) throws Exception {
        if (p.isEmpty()) {
            throw new Exception("Histórico vazio");
        }
        return p.pop();
    }

    public String consultar(PilhaString p) throws Exception {
        if (p.isEmpty()) {
            throw new Exception("Histórico vazio");
        }

        String topo = p.pop();
        p.push(topo);          

        return topo;
    }
}
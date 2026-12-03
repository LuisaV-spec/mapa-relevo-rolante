public class Legenda {

    public void mostraLegenda() {

        String leg = """
                ===== LEGENDA DO MAPA =====

                AUTOESTRADA - >
                SEM PAVIMENTAÇÃO - -
                TRÁFEGO PERMANENTE - ~
                TRÁFEGO PERIÓDICO - =
                CAMINHO CARROÇÁVEL - +
                PREFIXO DE ESTRADA ESTADUAL - 0

                CURSO D'ÁGUA
                  Intermitente - .
                  Perene - _

                DIVISA MUNICIPAL - #

                ZONAS URBANIZADAS
                  Fazenda - ?
                  Distritos - @
                  Localidades - &

                LINHAS DO RELEVO - '

                ===========================
                """;

        System.out.println(leg);
    }
}

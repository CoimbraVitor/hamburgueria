package br.com.toninburguer.pagamento;

public class LegacyCardMachine {
    public String chargeInCents(String client, int cents) {
        return "legacy-approved:" + client + ":" + cents;
    }
}

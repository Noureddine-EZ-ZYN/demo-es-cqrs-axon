package net.noureddine.demoescqrsaxon.events;

import lombok.AllArgsConstructor;
import lombok.Getter;

@Getter @AllArgsConstructor
public class AccountDebitedEvent {
    private String accounId;
    private double amount;
    private String currency;
}

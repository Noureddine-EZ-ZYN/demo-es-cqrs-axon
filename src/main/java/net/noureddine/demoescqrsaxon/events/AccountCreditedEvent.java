package net.noureddine.demoescqrsaxon.events;

import lombok.AllArgsConstructor;
import lombok.Getter;
import net.noureddine.demoescqrsaxon.enums.AccountStatus;

@Getter @AllArgsConstructor
public class AccountCreditedEvent {
    private String accounId;
    private double amount;
    private String currency;
}

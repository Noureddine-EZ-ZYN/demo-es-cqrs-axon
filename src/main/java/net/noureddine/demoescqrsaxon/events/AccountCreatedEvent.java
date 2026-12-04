package net.noureddine.demoescqrsaxon.events;

import lombok.AllArgsConstructor;
import lombok.Getter;
import net.noureddine.demoescqrsaxon.enums.AccountStatus;

@Getter @AllArgsConstructor
public class AccountCreatedEvent {
    private String accounId;
    private double initialBalance;
    private AccountStatus status;
    private String currency;
}

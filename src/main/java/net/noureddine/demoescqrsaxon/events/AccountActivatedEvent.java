package net.noureddine.demoescqrsaxon.events;

import lombok.AllArgsConstructor;
import lombok.Getter;
import net.noureddine.demoescqrsaxon.enums.AccountStatus;

@Getter @AllArgsConstructor
public class AccountActivatedEvent {
    private String accounId;
    private AccountStatus status;
}

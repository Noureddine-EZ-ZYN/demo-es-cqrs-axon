package net.noureddine.demoescqrsaxon.commands.aggregates;

import lombok.extern.slf4j.Slf4j;
import net.noureddine.demoescqrsaxon.commands.commands.AddAccountCommand;
import net.noureddine.demoescqrsaxon.enums.AccountStatus;
import net.noureddine.demoescqrsaxon.events.AccountCreatedEvent;
import org.axonframework.commandhandling.CommandHandler;
import org.axonframework.eventsourcing.EventSourcingHandler;
import org.axonframework.modelling.command.AggregateIdentifier;
import org.axonframework.modelling.command.AggregateLifecycle;
import org.axonframework.spring.stereotype.Aggregate;

@Aggregate
@Slf4j
public class AccountAggregate {
    @AggregateIdentifier
    private String accountId;
    private double balance;
    private AccountStatus status;
    //pour Axon

    public AccountAggregate() {
    }

    @CommandHandler
    public AccountAggregate(AddAccountCommand command) {
        log.info("########### AddAccountCommand Received ##############");
        if(command.getInitialBalance()<=0) throw new IllegalArgumentException("Balance");
        AggregateLifecycle.apply(new AccountCreatedEvent(
                command.getId(),
                command.getInitialBalance(),
                AccountStatus.CREATED,
                command.getCurrency()
        ));

    }
    @EventSourcingHandler
    public void on(AccountCreatedEvent event){
        log.info("########### AddCreatedCommand occured ##############");
        this.accountId=event.getAccounId();
        this.balance = event.getInitialBalance();
        this.status = event.getStatus();

    }

}

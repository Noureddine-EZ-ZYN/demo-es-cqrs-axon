package net.noureddine.demoescqrsaxon.commands.aggregates;

import lombok.extern.slf4j.Slf4j;
import net.noureddine.demoescqrsaxon.commands.commands.AddAccountCommand;
import net.noureddine.demoescqrsaxon.commands.commands.CreditAccountCommand;
import net.noureddine.demoescqrsaxon.commands.commands.DebitAccountCommand;
import net.noureddine.demoescqrsaxon.commands.commands.UpdateAccountStatusCommand;
import net.noureddine.demoescqrsaxon.enums.AccountStatus;
import net.noureddine.demoescqrsaxon.events.*;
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
        AggregateLifecycle.apply(new AccountActivatedEvent(
                command.getId(),
                AccountStatus.ACTIVATED

        ));

    }
    @EventSourcingHandler
    public void on(AccountCreatedEvent event){
        log.info("########### AddCreatedCommand occured ##############");
        this.accountId=event.getAccounId();
        this.balance = event.getInitialBalance();
        this.status = event.getStatus();

    }

    @EventSourcingHandler
    public void on(AccountActivatedEvent event){
        log.info("########### AccountActivatedEvent occured ##############");
    }

    @CommandHandler
    public void handle(CreditAccountCommand command) {

        log.info("########### CreditAccountCommand Received ###########");

        if (!AccountStatus.ACTIVATED.equals(status))
            throw new RuntimeException("Account is not activated");

        if (command.getAmount() <= 0)
            throw new IllegalArgumentException("Amount must be positive");

        AggregateLifecycle.apply(new AccountCreditedEvent(
                command.getId(),
                command.getAmount(),
                command.getCurrency()
        ));
    }

    @CommandHandler
    public void handle(DebitAccountCommand command) {
        log.info("########### DebitAccountCommand Received ##############");
        if(!(status.equals(AccountStatus.ACTIVATED))) throw new RuntimeException("Th account "+command.getId()+" Is not activated");
        if(command.getAmount()<=0) throw new IllegalArgumentException("Amount must be positive");
        AggregateLifecycle.apply(new AccountCreditedEvent(
                command.getId(),
                command.getAmount(),
                command.getCurrency()
        ));




    }
    @EventSourcingHandler
    public void on(AccountCreditedEvent event){
        log.info("########### AddCreatedCommand occured ##############");
        this.accountId=event.getAccounId();
        this.balance = this.balance + event.getAmount();
    }
    @EventSourcingHandler
    public void on(AccountDebitedEvent event){
        log.info("########### AddCreatedCommand occured ##############");
        this.accountId=event.getAccounId();
        this.balance = this.balance - event.getAmount();
    }

    @CommandHandler
    public void handle(UpdateAccountStatusCommand command) {
        log.info("########### UpdateAccountStatusCommand ##############");
        if(command.getStatus()== status) throw new RuntimeException("This account "+command.getId()+"Is already is"+command.getStatus());
        AggregateLifecycle.apply(new AccountStatusUpdatedEvent(
                command.getId(),
             command.getStatus()
        ));




    }
    @EventSourcingHandler
    public void on(AccountStatusUpdatedEvent event){
        log.info("########### AccountStatusUpdatedEvent occured ##############");
        this.accountId=event.getAccounId();
        this.status = event.getStatus();
    }
}

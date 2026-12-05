package net.noureddine.demoescqrsaxon.commands.controllers;

import net.noureddine.demoescqrsaxon.commands.commands.AddAccountCommand;
import net.noureddine.demoescqrsaxon.commands.commands.CreditAccountCommand;
import net.noureddine.demoescqrsaxon.commands.commands.DebitAccountCommand;
import net.noureddine.demoescqrsaxon.commands.commands.UpdateAccountStatusCommand;
import net.noureddine.demoescqrsaxon.commands.controllers.dtos.AddNewAccountRequestDTO;
import net.noureddine.demoescqrsaxon.commands.controllers.dtos.CreditAccountRequestDTO;
import net.noureddine.demoescqrsaxon.commands.controllers.dtos.DebitAccountRequestDTO;
import net.noureddine.demoescqrsaxon.commands.controllers.dtos.UpdateAccountStatusRequestDTO;
import org.axonframework.commandhandling.gateway.CommandGateway;
import org.axonframework.eventsourcing.eventstore.EventStore;
import org.springframework.web.bind.annotation.*;

import java.util.UUID;
import java.util.concurrent.CompletableFuture;
import java.util.stream.Stream;

@RestController
@RequestMapping("/commands/accounts")
public class AccountCommandController {
 private CommandGateway commandGateway;
 private EventStore eventStore;

    public AccountCommandController(CommandGateway commandGateway, EventStore eventStore) {
        this.commandGateway = commandGateway;
        this.eventStore = eventStore;
    }

    @PostMapping("/add")
    public CompletableFuture<String> addNewAccount(@RequestBody AddNewAccountRequestDTO request ){

  CompletableFuture<String> responce=commandGateway.send(new AddAccountCommand(
          UUID.randomUUID().toString(),
          request.initialBalance(),
          request.currency()
  ));
    return responce;

    }

    @PostMapping("/credit")
    public CompletableFuture<String> creditAccount(@RequestBody CreditAccountRequestDTO request ){

        CompletableFuture<String> responce=commandGateway.send(new CreditAccountCommand(
                request.accountId(),
                request.amount(),
                request.currency()
        ));
        return responce;

    }

    @PostMapping("/debit")
    public CompletableFuture<String> debitAccount(@RequestBody DebitAccountRequestDTO request ){

        CompletableFuture<String> responce=commandGateway.send(new DebitAccountCommand(
                request.accountId(),
                request.amount(),
                request.currency()
        ));
        return responce;

    }

    @PutMapping("/updateStatus")
    public CompletableFuture<String> updateStatus(@RequestBody UpdateAccountStatusRequestDTO request ){

        CompletableFuture<String> responce=commandGateway.send(new UpdateAccountStatusCommand(
                request.accountId(),
                request.accountStatus()
        ));
        return responce;

    }

    @ExceptionHandler(Exception.class)
    public String exceptionHandler(Exception exception){
        return exception.getMessage();
    }

    @GetMapping("/events/{accountId}")
    public Stream eventStore(@PathVariable String accountId){
        return eventStore.readEvents(accountId).asStream();
    }
}

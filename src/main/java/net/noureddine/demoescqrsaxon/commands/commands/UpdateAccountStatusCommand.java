package net.noureddine.demoescqrsaxon.commands.commands;


import lombok.AllArgsConstructor;
import lombok.Getter;

import net.noureddine.demoescqrsaxon.enums.AccountStatus;
import org.axonframework.modelling.command.TargetAggregateIdentifier;

@Getter
@AllArgsConstructor
public class UpdateAccountStatusCommand {
    @TargetAggregateIdentifier
    private String id;
    AccountStatus status;
}

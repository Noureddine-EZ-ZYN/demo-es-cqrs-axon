package net.noureddine.demoescqrsaxon.commands.controllers.dtos;

import net.noureddine.demoescqrsaxon.enums.AccountStatus;

public record UpdateAccountStatusRequestDTO(String accountId , AccountStatus accountStatus) {

}

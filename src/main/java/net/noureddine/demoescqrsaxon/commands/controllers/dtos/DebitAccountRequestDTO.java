package net.noureddine.demoescqrsaxon.commands.controllers.dtos;

public record DebitAccountRequestDTO(String accountId , double amount , String currency) {

}

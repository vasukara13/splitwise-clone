package org.example.service


import org.example.model.User
import org.example.model.Expense


//Positive → others owe them
//Negative → they owe others

// payer amount , divied by toal users ,and this minus from eveyone then add toatl to the apyers account

class ExpenseService {

    fun add_expense(expense: Expense,user: MutableMap<String,User>) {
        val participants =expense.participant_user_id
        val splitamount  =expense.amount/participants.size

        // updating balance for each user
        for(userId in participants){
            val user=user[userId]
                ?: error("$userId is not a valid user")

            user.balance -=splitamount
        }
        val payer=user[expense.paid_by_id] ?: error("$expense is not a payer user")
        payer.balance +=expense.amount
    }
}
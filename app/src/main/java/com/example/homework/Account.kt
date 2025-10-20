package com.example.homework

open class Account(val accountNumber: String, val ownerName: String) {
    private var balance: Double = 0.0
    fun getBalance(): Double{
        return balance
    }
    fun deposit(amount: Double){
        if(balance > 0){
            balance += amount
            println("Successfully Deposited $amount! New Balance: $balance")
        }
        else{
            println("Error")
        }
    }
    open fun withdraw(amount: Double){
        if(amount > 0 && balance >= amount){
            balance -= amount
            println("Withdrawn $amount. New Balance: $balance")
        }
        else{
            println("Withdrawal failed.")
        }
    }
    fun printInfo() {
        println("-------------------------")
        println("Account Info:")
        println("Account Number: $accountNumber")
        println("Owner: $ownerName")
        println("Balance: $$balance")
        println("-------------------------")
    }
}
class SavingsAccount(
    accountNumber: String,
    ownerName: String
) : Account(accountNumber, ownerName) {

    override fun withdraw(amount: Double) {
        if (amount > 500) {
            println("Transaction limit exceeded!")
        } else {
            super.withdraw(amount)
        }
    }
}
class VIPAccount(accountNumber: String, ownerName: String, val transactionFee: Double = 2.0) : Account(accountNumber,ownerName){
    override fun withdraw(amount: Double) {
        val totalAmount = amount + transactionFee
        if(getBalance() >= totalAmount){
            super.withdraw(amount + transactionFee)
            println("Transaction Fee of $transactionFee Applied!")
        }
        else{
            println("Withdrawal failed Due to Insufficient funds.")
        }
    }
}
fun main(){
    val acc1 = SavingsAccount("S101", "გიორგი გ.")
    val acc2 = VIPAccount("V202", "მარიამი ა.")

    acc1.deposit(1000.0)
    acc1.withdraw(300.0)
    acc1.withdraw(600.0)

    acc2.deposit(1000.0)
    acc2.withdraw(50.0)
    acc2.printInfo()
}
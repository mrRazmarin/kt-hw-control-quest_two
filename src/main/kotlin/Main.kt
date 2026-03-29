import kotlin.math.max

fun main() {

    transfer("Mastercard", 0, 150_000)

    transfer("Mastercard", 50_000, 50_000)

    transfer("Мир", 0, 150_000)

    transfer("Visa", 0, 160_000)
}

fun transfer(
    cardType: String = "Мир",
    previousTransfersMonth: Int = 0,
    amountTransfer: Int
) {
    val dailyLimit = 150_000
    val monthlyLimit = 600_000
    val mastercardMonthLimit = 75_000

    if (amountTransfer > dailyLimit) {
        println("Операция отклонена. Превышен суточный лимит ($dailyLimit руб.)")
        return
    }

    val totalMonthTransfers = previousTransfersMonth + amountTransfer
    if (totalMonthTransfers > monthlyLimit) {
        println("Операция отклонена. Превышен месячный лимит ($monthlyLimit руб.)")
        return
    }
    val commission = when (cardType.lowercase()) {
        "mastercard", "мастекард" -> {
            val taxableAmount = max(0, totalMonthTransfers - mastercardMonthLimit)
            taxableAmount * 0.006 + 20
        }
        "visa" -> {
            val calculatedFee = amountTransfer * 0.0075

            max(35.0, calculatedFee)
        }
        "мир", "mir" -> 0.0
        else -> {
            println("Неизвестный тип карты")
            return
        }
    }

    println("Комиссия за перевод составит: ${"%.2f".format(commission)} руб.")
}
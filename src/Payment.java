public abstract class Payment {

    /*
     * Contrato:
     * Recibe un importe positivo en centavos.
     * Devuelve el importe cobrado inmediatamente.
     * En un pago inmediato devuelve el importe completo.
     * En un pago diferido devuelve cero.
     */
    public abstract long pay(long amountCents);
}
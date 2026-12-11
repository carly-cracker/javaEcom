import java.time.format.DateTimeFormatter;

/** Builds the order summary / receipt text. */
public final class Receipt {
    private Receipt() { }

    public static String generate(Order o) {
        StringBuilder sb = new StringBuilder();
        String line = "=".repeat(62);
        sb.append(line).append('\n');
        sb.append(o.getStatus() == Order.Status.PAID ? "RECEIPT" : "ORDER SUMMARY (NOT PAID)")
          .append("  -  ").append(o.getId()).append('\n');
        sb.append("Date     : ").append(o.getCreatedAt().format(DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm"))).append('\n');
        sb.append("Customer : ").append(o.getCustomer().getName()).append(" <").append(o.getCustomer().getEmail()).append(">\n");
        sb.append("-".repeat(62)).append('\n');
        for (CartItem i : o.getItems()) {
            sb.append(String.format("%-30s %3d x %,10.2f = %,11.2f%n",
                    i.getProduct().getName(), i.getQuantity(), i.getProduct().getUnitPrice(), i.getLineTotal()));
        }
        sb.append("-".repeat(62)).append('\n');
        sb.append(String.format("%-44s %,15.2f%n", "Subtotal", o.getSubtotal()));
        for (var d : o.getAppliedDiscounts().entrySet())
            sb.append(String.format("%-44s %,15.2f%n", "Discount: " + d.getKey(), -d.getValue()));
        sb.append(String.format("%-44s %,15.2f%n", "Delivery (" + o.getDelivery().getName() + ", "
                + o.getDelivery().getEstimate() + ")", o.getDeliveryCost()));
        sb.append(String.format("%-44s %,15.2f%n", "TOTAL (KES)", o.getTotal()));
        sb.append("-".repeat(62)).append('\n');
        sb.append("Payment  : ").append(o.getPaymentName()).append(" - ").append(o.getPaymentResult().getMessage()).append('\n');
        if (o.getPaymentResult().isSuccess())
            sb.append("Reference: ").append(o.getPaymentResult().getReference()).append('\n');
        sb.append("Status   : ").append(o.getStatus()).append('\n');
        sb.append(line);
        return sb.toString();
    }
}
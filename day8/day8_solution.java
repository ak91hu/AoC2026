public class Day8 {
    public static void main(String[] args) {
        String seed = args[0];
        int start = Integer.parseInt(args[1]);    // a jelszó kezdete (1-től indexelve)
        int length = Integer.parseInt(args[2]);   // a jelszó hossza

        StringBuilder text = new StringBuilder(seed);
        int needed = start - 1 + length;          // ennyi betű kell legalább

        int step = 1;
        while (text.length() < needed) {
            String part = text.substring(step - 1, 2 * step - 1);
            text.append(new StringBuilder(part).reverse());
            step++;
        }

        System.out.println(text.substring(start - 1, start - 1 + length));
    }
}

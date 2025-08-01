public class Country {
    private String name;
    private String capital;
    private String currency;

    public Country(String name, String capital, String currency) {
        this.name = name;
        this.capital = capital;
        this.currency = currency;
    }

    public String getName() {
        return name;
    }

    public String getCapital() {
        return capital;
    }

    public String getCurrency() {
        return currency;
    }

    @Override
    public String toString() {
        return "Country: " + name + ", Capital: " + capital + ", Currency: " + currency;
    }
}

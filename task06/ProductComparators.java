package task06;

import java.util.Comparator;

public final class ProductComparators {
    private ProductComparators() {
    }

    public static Comparator<Product> byName() {
        return (p1, p2) -> p1.getName().compareToIgnoreCase(p2.getName());
    }

    public static Comparator<Product> byCode() {
        return (p1, p2) -> p1.getCode().compareTo(p2.getCode());
    }

    public static Comparator<Product> byPriceAscending() {
        return (p1, p2) -> p1.getPriceAfterDiscount().compareTo(p2.getPriceAfterDiscount());
    }

    public static Comparator<Product> byPriceDescending() {
        return (p1, p2) -> p2.getPriceAfterDiscount().compareTo(p1.getPriceAfterDiscount());
    }

    public static Comparator<Product> byCategoryAndPrice() {
        return (p1, p2) -> {
            int categoryCompare = p1.getCategory().compareTo(p2.getCategory());
            if (categoryCompare != 0) {
                return categoryCompare;
            }
            return p1.getPriceAfterDiscount().compareTo(p2.getPriceAfterDiscount());
        };
    }

    public static Comparator<Product> byStockQuantity() {
        return (p1, p2) -> Integer.compare(p2.getStockQuantity(), p1.getStockQuantity());
    }

    public static Comparator<Product> byProfit() {
        return (p1, p2) -> p2.calculatePotentialProfit().compareTo(p1.calculatePotentialProfit());
    }

    public static Comparator<Product> byManufacturer() {
        return (p1, p2) -> {
            int manufacturerCompare = p1.getManufacturer().compareToIgnoreCase(p2.getManufacturer());
            if (manufacturerCompare != 0) {
                return manufacturerCompare;
            }
            return p1.getName().compareToIgnoreCase(p2.getName());
        };
    }

    public static Comparator<Product> byRating() {
        return (p1, p2) -> {
            int ratingCompare = Double.compare(p2.getRating(), p1.getRating());
            if (ratingCompare != 0) {
                return ratingCompare;
            }
            return Integer.compare(p2.getReviewCount(), p1.getReviewCount());
        };
    }

    public static Comparator<Product> byDaysInStock() {
        return (p1, p2) -> Integer.compare(p2.getDaysInStock(), p1.getDaysInStock());
    }

    public static Comparator<Product> byStatus() {
        return (p1, p2) -> {
            int statusCompare = p1.getStatus().compareTo(p2.getStatus());
            if (statusCompare != 0) {
                return statusCompare;
            }
            return Integer.compare(p1.getStockQuantity(), p2.getStockQuantity());
        };
    }

    public static Comparator<Product> multiCriteria() {
        return (p1, p2) -> {
            int categoryCompare = p1.getCategory().compareTo(p2.getCategory());
            if (categoryCompare != 0) {
                return categoryCompare;
            }

            int ratingCompare = Double.compare(p2.getRating(), p1.getRating());
            if (ratingCompare != 0) {
                return ratingCompare;
            }

            int priceCompare = p1.getPriceAfterDiscount().compareTo(p2.getPriceAfterDiscount());
            if (priceCompare != 0) {
                return priceCompare;
            }

            return p1.getName().compareToIgnoreCase(p2.getName());
        };
    }
}

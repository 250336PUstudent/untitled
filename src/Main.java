import java.util.Random;
public class Main {
    public static void main(String[] args) {
        int sum = 0;
        for (String arg : args) {
            sum += Integer.parseInt(arg);
        }
        System.out.println("Total: " + sum);
    }
}
public class Main {
    public static void main(String[] args) {
        Random rand = new Random();
        int r = rand.nextInt(10) + 1;
        double circumference = 2 * Math.PI * r;
        double area = Math.PI * r * r;
        System.out.println("Radius: " + r);
        System.out.printf("Circumference: %.2f%n", circumference);
        System.out.printf("Area: %.2f%n", area);
    }
}
public class Main {
    public static void main(String[] args) {
        if (args.length == 0) {
            System.out.println("Invalid score");
            return;
        }
        int score = Integer.parseInt(args[0]);
        if (score < 0 || score > 100) {
            System.out.println("Invalid score");
        } else if (score >= 90) {
            System.out.println("Grade: A");
        } else if (score >= 80) {
            System.out.println("Grade: B");
        } else if (score >= 70) {
            System.out.println("Grade: C");
        } else if (score >= 60) {
            System.out.println("Grade: D");
        } else {
            System.out.println("Grade: F");
        }
    }
}
public class Main {
    public static void main(String[] args) {
        if (args.length < 2) {
            System.out.println("Invalid input");
            return;
        }
        double weight = Double.parseDouble(args[0]);
        double height = Double.parseDouble(args[1]);
        double bmi = weight / (height * height);
        System.out.printf("BMI: %.2f%n", bmi);
        if (bmi < 18.5) {
            System.out.println("Underweight");
        } else if (bmi < 25) {
            System.out.println("Normal weight");
        } else if (bmi < 30) {
            System.out.println("Overweight");
        } else {
            System.out.println("Obese");
        }
    }
}
public class Main {
    public static void main(String[] args) {
        if (args.length == 0) {
            System.out.println("Invalid input");
            return;
        }

        int n = Integer.parseInt(args[0]);
        int sum = 0;

        for (int i = 1; i <= n; i++) {
            sum += i * i;
        }

        System.out.println("Sum = " + sum);
    }
}
public class Main {
    public static void main(String[] args) {
        int n = Integer.parseInt(args[0]);
        long fact = 1;
        for (int i = 1; i <= n; i++) {
            fact *= i;
        }
        System.out.println("Factorial " + fact);
    }
}
public class Main {
    public static void main(String[] args) {
        int n = Math.abs(Integer.parseInt(args[0]));
        int count = 0;
        if (n == 0) {
            count = 1;
        } else {
            while (n > 0) {
                count++;
                n /= 10;
            }
        }
        System.out.println(count);
    }
}
public class Main {
    public static void main(String[] args) {
        int n = Integer.parseInt(args[0]);
        int reverse = 0;
        while (n != 0) {
            reverse = reverse * 10 + (n % 10);
            n /= 10;
        }
        System.out.println("Reverse: " + reverse);
    }
}
public class Main {
    public static void main(String[] args) {
        int limit = Integer.parseInt(args[0]);
        double sum = 0.0;
        int sign = 1;
        for (int i = 1; i <= limit; i += 2) {
            sum += sign * (1.0 / i);
            sign *= -1;
        }
        double pi = 4 * sum;
        System.out.printf("Value: %.5f%n", pi);
    }
}
public class Main {
    public static void main(String[] args) {
        Random rand = new Random();
        int heads = 0;
        int tails = 0;
        for (int i = 0; i < 100; i++) {
            if (rand.nextInt(2) == 0)
                heads++;
            else
                tails++;
        }
        System.out.println("Heads: " + heads);
        System.out.println("Tails: " + tails);
    }
}
public class Main {
    public static void main(String[] args) {
        int year = Integer.parseInt(args[0]);

        if ((year % 400 == 0) || (year % 4 == 0 && year % 100 != 0)) {
            System.out.println("Leap year");
        } else {
            System.out.println("Not a leap year");
        }
    }
}

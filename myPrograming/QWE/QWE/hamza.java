public class hamza {
    public static void main(String[] args) {
        Square square = new Square();
        Circle circle = new Circle();
        square.squarespace();
        circle.circlespace();
    }

    class squareSapce {
        short lingth, width = 10;
        int space = width * lingth;

        squareSapce(short lingth, short width, short spase) {
        }
    }

    class shape extends squareSapce {
    @Override
    int space() 
        return (lingth * width);
    }

        void squreprint() {
            System.out.print("area of square is ; " + space());
        }

}
public class PhraseOMatic {
    public static void main(String[] args) {
        String[] worldListOne ={"24/7", "B-To-B", "win-win", "smart", "dynamic"};
        String[] wordListTwo  ={"empowered","focused", "targeted", "shared"};
        String[] worldListThree ={"process","solution","architecture","strategy","vision"};

        int oneLength = worldListOne.length;
        int twoLength = wordListTwo.length;
        int threeLength = worldListThree.length;

        int rand1 = (int)(Math.random()*oneLength);
        int rand2 = (int)(Math.random()*twoLength);
        int rand3 = (int)(Math.random()*threeLength);

        String phrase = worldListOne[rand1] + " " + wordListTwo[rand2] + " " + worldListThree[rand3];

        System.out.println("what we need is a " + phrase);
    }
}
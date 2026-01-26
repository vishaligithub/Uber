package splitwise.core;

public class SplitFactory {

    public static SplitStrategy getStrategy(SplitType splitType){
        switch (splitType){
            case EQUAL:
                return new EqualSplitStrategy();
            case PERCENTAGE:
                return new PercentageSplitStrategy();
        }
        return null;
    }
}

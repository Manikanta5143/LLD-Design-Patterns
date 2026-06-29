abstract class Template{
    public final void PrepareDrink(){
        BoilMilk();
        AddIngredient();
        PourIntoCup();

    }
    public void BoilMilk(){
        System.out.println("Milk boiled");
    }
    abstract void AddIngredient();
    public void PourIntoCup(){
        System.out.println("poured into cup");
    }
}
class Tea extends Template{
    public void AddIngredient(){
        System.out.println("Added tea powder");
    }
}
class Coffee1 extends Template{
    public void AddIngredient(){
        System.out.println("Added coffee powder");
    }
}

public class TemplatePattern {
    public static void main(String[] args) {
        Template template=new Tea();
        template.PrepareDrink();
        template=new Coffee1();
        template.PrepareDrink();
    }
}

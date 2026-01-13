interface Button{
    void render(String message);
}
interface CheckBox{
    void render(String message);
}
interface TextField{
    void render(String message);
}


class WindowsButton implements Button{
    public void render(String message){
        System.out.println(message);
    }
}

class WindowsCheckBox implements CheckBox{
    public void render(String message){
        System.out.println(message);
    }
}
class WindowsTextField implements TextField{
    public void render(String message){
        System.out.println(message);
    }
}

class LinuxButton implements Button{
    public void render(String message){
        System.out.println(message);
    }
}

class LinuxCheckBox implements CheckBox{
    public void render(String message){
        System.out.println(message);
    }
}
class LinuxTextField implements TextField{
    public void render(String message){
        System.out.println(message);
    }
}



class MacButton implements Button{
    public void render(String message){
        System.out.println(message);
    }
}

class MacCheckBox implements CheckBox{
    public void render(String message){
        System.out.println(message);
    }
}
class MacTextField implements TextField{
    public void render(String message){
        System.out.println(message);
    }
}

interface UIFactory{
    public Button createButton();
    public CheckBox createCheckBox();
    public TextField createTextField();
}



class WindowsUIFactory implements UIFactory{
public Button createButton(){
    return new WindowsButton();
}
    public TextField createTextField(){
        return new WindowsTextField();
    }
    public CheckBox createCheckBox(){
        return new WindowsCheckBox();
    }
}


class MacUIFactory implements UIFactory{
    public Button createButton(){
        return new MacButton();
    }
    public TextField createTextField(){
        return new MacTextField();
    }
    public CheckBox createCheckBox(){
        return new MacCheckBox();
    }
}

class LinuxUIFactory implements UIFactory{
    public Button createButton(){
        return new LinuxButton();
    }
    public TextField createTextField(){
        return new LinuxTextField();
    }
    public CheckBox createCheckBox(){
        return new LinuxCheckBox();
    }
}

class ClientApplication {
    final private Button button;
    final private CheckBox checkBox;
    final private TextField textField;
    public ClientApplication(UIFactory factory){
        button = factory.createButton();
        checkBox = factory.createCheckBox();
        textField = factory.createTextField();
    }
    public void renderButton(String message){
        button.render(message);
    }
    public void renderTextField(String message){
        textField.render(message);
    }
    public void renderCheckBox(String message){
        checkBox.render(message);
    }
}


public class UIRenderEngine {
    public static void main(String[] args){
        UIFactory uiFactory = new MacUIFactory();
        ClientApplication UIclient = new ClientApplication(uiFactory);
        UIclient.renderButton("Rendering Mac Button");
        UIclient.renderCheckBox("Rendering Mac Check Box");
        UIclient.renderTextField("Rendering Mac Text Field");
    }
}

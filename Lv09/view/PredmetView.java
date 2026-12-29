package view;

import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.TextField;
import javafx.scene.layout.HBox;
import javafx.scene.layout.VBox;

public class PredmetView extends VBox {
    private final TextField nazivField = new TextField();
    private final TextField ectsField = new TextField();
    private final Label porukaLabel = new Label();
    private final Button dodajButton = new Button("Dodaj predmet");

    public PredmetView() {
        super(10);
        setPadding(new Insets(20));
        setPrefWidth(420);

        nazivField.setPromptText("Unesite naziv predmeta");
        ectsField.setPromptText("Unesite ECTS (npr. 6 ili 7.5)");

        getChildren().addAll(
                new Label("Naziv predmeta:"), nazivField,
                new Label("ECTS krediti:"), ectsField,
                new HBox(dodajButton), porukaLabel
        );
        HBox dugmeRed = (HBox) getChildren().get(4);
        dugmeRed.setAlignment(Pos.CENTER_RIGHT);
    }

    public String getNaziv() { return nazivField.getText(); }
    public String getEcts() { return ectsField.getText(); }
    public void ocistiPolja() { nazivField.clear(); ectsField.clear(); }
    public void setPoruka(String poruka) { porukaLabel.setText(poruka); }
    public Button getDodajButton() { return dodajButton; }
}

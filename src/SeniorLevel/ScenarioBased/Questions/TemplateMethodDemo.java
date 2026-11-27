package SeniorLevel.ScenarioBased.Questions;

abstract class ReportGeneratorTemplate {

	public final void generate() {
		loadData();
		format();
		export();
	}

	protected void loadData() {
		System.out.println("Loading data ");

	}

	protected abstract void format();

	protected void export() {
		System.out.println("Exporting data ");
	}
}

class PdfReportGenerator extends ReportGeneratorTemplate {

	@Override
	protected void format() {
		// TODO Auto-generated method stub
		System.out.println("Formating report as pdf");
	}

}

class ExcelRreportGenerator extends ReportGeneratorTemplate {
	@Override
	protected void format() {
		// TODO Auto-generated method stub
		System.out.println("Formating report as excel");
	}
}

public class TemplateMethodDemo {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		ReportGeneratorTemplate pdf = new PdfReportGenerator();

		pdf.generate();

		System.out.println("............");

		ReportGeneratorTemplate excel = new ExcelRreportGenerator();
		excel.generate();

	}

}

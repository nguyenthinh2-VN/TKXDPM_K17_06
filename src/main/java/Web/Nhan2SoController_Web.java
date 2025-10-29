package Web;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import nhan2so.InputBoundary;
import nhan2so.InputData;
import nhan2so.Nhan2So;
import nhan2so.Nhan2SoControl;
import presenters.Nhan2SoPresenter;
import presenters.Nhan2SoViewModel;

import java.io.IOException;

@WebServlet("/nhan2so")
public class Nhan2SoController_Web extends HttpServlet {
    private InputBoundary inputBoundary;

    @Override
    protected void doPost(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {

        //Controller nhận dữ liệu từ web
        String strNum1 = req.getParameter("num1");
        String strNum2 = req.getParameter("num2");

        //Chuyển đổi dữ liệu thành int (InputData)
        InputData inputData = new InputData();
        inputData.num1 = Integer.parseInt(strNum1);
        inputData.num2 = Integer.parseInt(strNum2);

        Nhan2So n2soEntity = new Nhan2So();
        Nhan2SoViewModel ViewModel = new Nhan2SoViewModel();
        Nhan2SoPresenter n2soPresenter = new Nhan2SoPresenter(ViewModel);
        InputBoundary in = new Nhan2SoControl(n2soPresenter, n2soEntity);
        in.execute(inputData);

        //chờ kêết quả từ ViewModel và đưa lên JSP
        //Nhét vào package
        req.setAttribute("model", ViewModel);

        //Đẩy sang UI JSP
        req.getRequestDispatcher("result.jsp").forward(req, resp);

    }
}

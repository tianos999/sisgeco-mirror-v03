package alertas.dao;

import static org.mockito.ArgumentMatchers.any;
import static org.mockito.ArgumentMatchers.eq;
import static org.mockito.Mockito.atLeastOnce;
import static org.mockito.Mockito.times;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

import javax.sql.DataSource;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.MockedStatic;
import org.mockito.Mockito;
import org.mockito.junit.jupiter.MockitoExtension;
import org.springframework.jdbc.datasource.DataSourceTransactionManager;

import alertas.dao.entity.DAOTbNotificacionAlerta;
import alertas.entity.TbNotificacionAlerta;
import sisgeco.seguridad.ws.unicasesion.SisgecoWsLector;

@ExtendWith(MockitoExtension.class)
public class AdministrarAlertasDAOTest {

    @Mock
    private SisgecoWsLector sisgecoWsLector;

    @Mock
    private DataSourceTransactionManager txManager;

    @Mock
    private DataSource dataSource;

    @InjectMocks
    private AdministrarAlertasDAO dao;

    @BeforeEach
    public void setup() {
        when(txManager.getDataSource()).thenReturn(dataSource);
        dao.setDsComercialAlertas(txManager);
    }

    @Test
    public void testGuardarMensajeUsuario() throws Exception {
        try (MockedStatic<DAOTbNotificacionAlerta> mockStatic = Mockito.mockStatic(DAOTbNotificacionAlerta.class)) {
            // Arrange
            String dniOrig = "12345678";
            String dniDest = "87654321";
            String mensaje = "Hola mundo";

            // Act
            dao.guardarMensajeUsuario(dniOrig, dniDest, mensaje);

            // Assert
            mockStatic.verify(() ->
                DAOTbNotificacionAlerta.insertar(eq(dataSource), any(TbNotificacionAlerta.class)), times(1)
            );

            verify(sisgecoWsLector, atLeastOnce()).notificarMensajesUsuariosEvento();
        }
    }
}

import { useState } from "react";
import { Link, useNavigate } from "react-router";
import {
    ArrowLeft,
    AlertTriangle,
    Eye,
    EyeOff,
    Trash2,
    X,
} from "lucide-react";

import userService from "../../services/userService";
import { useAuth } from "../../contexts/AuthContext";
import { useNotification } from "../../contexts/NotificationContext";

import "./DeleteAccount.css";

export default function DeleteAccount() {
    const navigate = useNavigate();
    const { logout } = useAuth();
    const { notify } = useNotification();

    const [contrasenaActual, setContrasenaActual] = useState("");
    const [mostrarContrasena, setMostrarContrasena] = useState(false);
    const [mostrarConfirmacion, setMostrarConfirmacion] = useState(false);
    const [loading, setLoading] = useState(false);

    const handleDeleteAccount = async (event) => {
        event.preventDefault();

        if (!contrasenaActual.trim()) {
            notify("Introduce tu contraseña actual.", "error");
            return;
        }

        setLoading(true);

        try {
            const verification = await userService.verifyPassword(
                contrasenaActual
            );

            if (verification.bloqueado) {
                setMostrarConfirmacion(false);

                logout();
                navigate("/publico", { replace: true });

                notify(
                    "Has superado el número máximo de intentos. "
                    + "Tu sesión se ha cerrado y la verificación "
                    + "estará bloqueada durante 5 minutos.",
                    "error"
                );

                return;
            }

            if (!verification.verified) {
                notify(
                    `${verification.message} Te quedan ${verification.intentosRestantes} intentos.`,
                    "error"
                );

                return;
            }

            await userService.deleteAccount();

            setMostrarConfirmacion(false);

            logout();
            navigate("/publico", { replace: true });

            notify(
                "Tu cuenta de AlzheCare ha sido eliminada definitivamente.",
                "success"
            );
        } catch (error) {
            notify(
                error.message || "No se pudo eliminar la cuenta.",
                "error"
            );
        } finally {
            setLoading(false);
        }
    };

    return (
        <main className="delete-account-page">
            <Link
                to="/gestion-datos-personales"
                className="delete-account-back"
            >
                <ArrowLeft size={18} />
                Volver a gestión de datos
            </Link>

            <header className="delete-account-heading">
                <span className="delete-account-eyebrow">
                    ELIMINACIÓN DE CUENTA
                </span>
                <h1>Eliminar cuenta</h1>
                <p>
                    Solicita la eliminación definitiva de tu cuenta
                    de AlzheCare.
                </p>
            </header>

            <section className="delete-account-warning">
                <div className="delete-account-warning-icon">
                    <AlertTriangle size={23} />
                </div>

                <div>
                    <h2>Esta acción es irreversible</h2>
                    <p>
                        Al eliminar tu cuenta, perderás el acceso a ella
                        y tus datos personales de usuario serán eliminados.
                        No podrás recuperar tu cuenta una vez completado
                        el proceso.
                    </p>
                </div>
            </section>

            <section className="delete-account-content">
                <h2>Confirmación de identidad</h2>
                <p>
                    Para continuar, deberás introducir tu contraseña
                    actual.
                </p>

                <form
                    onSubmit={(event) => {
                        event.preventDefault();
                        setMostrarConfirmacion(true);
                    }}
                >
                    <label htmlFor="delete-account-password">
                        Contraseña actual
                    </label>

                    <div className="delete-account-password-wrapper">
                        <input
                            id="delete-account-password"
                            type={mostrarContrasena ? "text" : "password"}
                            value={contrasenaActual}
                            onChange={(event) =>
                                setContrasenaActual(event.target.value)
                            }
                            autoComplete="current-password"
                            placeholder="Introduce tu contraseña"
                            disabled={loading}
                        />

                        <button
                            type="button"
                            className="delete-account-toggle-password"
                            onClick={() =>
                                setMostrarContrasena((prev) => !prev)
                            }
                            aria-label={
                                mostrarContrasena
                                    ? "Ocultar contraseña"
                                    : "Mostrar contraseña"
                            }
                        >
                            {mostrarContrasena ? (
                                <EyeOff size={19} />
                            ) : (
                                <Eye size={19} />
                            )}
                        </button>
                    </div>

                    <button
                        type="submit"
                        className="delete-account-submit"
                        disabled={loading || !contrasenaActual.trim()}
                    >
                        <Trash2 size={18} />
                        Continuar con la eliminación
                    </button>
                </form>
            </section>

            {mostrarConfirmacion && (
                <div
                    className="delete-account-overlay"
                    onClick={() => setMostrarConfirmacion(false)}
                >
                    <div
                        className="delete-account-dialog"
                        role="dialog"
                        aria-modal="true"
                        aria-labelledby="delete-account-dialog-title"
                        aria-describedby="delete-account-dialog-description"
                        onClick={(event) => event.stopPropagation()}
                    >
                        <button
                            type="button"
                            className="delete-account-dialog-close"
                            aria-label="Cerrar ventana"
                            onClick={() =>
                                setMostrarConfirmacion(false)
                            }
                            disabled={loading}
                        >
                            <X size={20} />
                        </button>

                        <div className="delete-account-dialog-icon">
                            <Trash2 size={25} />
                        </div>

                        <h2 id="delete-account-dialog-title">
                            ¿Eliminar definitivamente tu cuenta?
                        </h2>

                        <p id="delete-account-dialog-description">
                            Esta acción no se puede deshacer. Tu cuenta
                            será eliminada permanentemente.
                        </p>

                        <div className="delete-account-dialog-actions">
                            <button
                                type="button"
                                className="delete-account-cancel"
                                onClick={() =>
                                    setMostrarConfirmacion(false)
                                }
                                disabled={loading}
                            >
                                Cancelar
                            </button>

                            <button
                                type="button"
                                className="delete-account-confirm"
                                onClick={handleDeleteAccount}
                                disabled={loading}
                            >
                                {loading
                                    ? "Eliminando..."
                                    : "Eliminar definitivamente"}
                            </button>
                        </div>
                    </div>
                </div>
            )}
        </main>
    );
}
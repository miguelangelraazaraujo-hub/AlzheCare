import { Link } from "react-router";
import {
    ArrowLeft,
    UserRound,
    Trash2,
    LockKeyhole,
    ChevronRight,
} from "lucide-react";

import "./AccountManagement.css";

const sections = [
    {
        title: "Información personal",
        description: "Consulta y gestiona la información de tu cuenta.",
        options: [
            {
                title: "Mi perfil",
                description: "Consulta y modifica tus datos personales.",
                path: "/perfil",
                icon: UserRound,
            },
            {
                title: "Eliminar cuenta",
                description: "Elimina definitivamente tu cuenta de AlzheCare.",
                path: "/eliminar-cuenta",
                icon: Trash2,
                danger: true,
            },
        ],
    },
    {
        title: "Seguridad",
        description: "Gestiona la seguridad y el acceso a tu cuenta.",
        options: [
            {
                title: "Cambiar contraseña",
                description: "Actualiza tu contraseña de acceso.",
                path: "/cambiar-contrasena",
                icon: LockKeyhole,
            },
        ],
    },
];

export default function AccountManagement() {
    return (
        <main className="account-management-page">
            <Link to="/mas" className="account-management-back">
                <ArrowLeft size={18} />
                Volver a Más
            </Link>

            <header className="account-management-heading">
                <span className="account-management-eyebrow">
                    GESTION DE DATOS PERSONALES
                </span>
            </header>

            <div className="account-management-sections">
                {sections.map((section) => (
                    <section
                        className="account-management-section"
                        key={section.title}
                    >
                        <div className="account-management-section-heading">
                            <h2>{section.title}</h2>
                            <p>{section.description}</p>
                        </div>

                        <div className="account-management-options">
                            {section.options.map((option) => {
                                const Icon = option.icon;

                                return (
                                    <Link
                                        key={option.path}
                                        to={option.path}
                                        className={`account-management-option ${option.danger
                                            ? "account-management-option-danger"
                                            : ""
                                            }`}
                                    >
                                        <div className="account-management-option-icon">
                                            <Icon
                                                size={21}
                                                strokeWidth={1.8}
                                            />
                                        </div>

                                        <div className="account-management-option-content">
                                            <h3>{option.title}</h3>
                                            <p>{option.description}</p>
                                        </div>

                                        <ChevronRight
                                            size={20}
                                            className="account-management-option-arrow"
                                            aria-hidden="true"
                                        />
                                    </Link>
                                );
                            })}
                        </div>
                    </section>
                ))}
            </div>
        </main>
    );
}
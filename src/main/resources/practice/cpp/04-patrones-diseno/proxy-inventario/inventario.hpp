#pragma once
#include <optional>
struct Inventario {
    virtual ~Inventario() = default;
    virtual std::optional<int> cantidad() const = 0;
};
class Real final : public Inventario {
public:
    std::optional<int> cantidad() const override { return 12; }
};

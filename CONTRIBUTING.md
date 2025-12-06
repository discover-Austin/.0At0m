# Contributing to .0At0m

Thank you for your interest in contributing to .0At0m! This document provides guidelines and information for contributors.

## Table of Contents

- [Code of Conduct](#code-of-conduct)
- [Getting Started](#getting-started)
- [Development Setup](#development-setup)
- [Making Changes](#making-changes)
- [Coding Standards](#coding-standards)
- [Testing Requirements](#testing-requirements)
- [Submitting Changes](#submitting-changes)
- [Review Process](#review-process)
- [Release Process](#release-process)

## Code of Conduct

This project adheres to a Code of Conduct. By participating, you are expected to uphold this code. Please report unacceptable behavior to the maintainers.

### Our Standards

- Be respectful and inclusive
- Welcome newcomers and help them learn
- Focus on constructive criticism
- Accept responsibility for mistakes
- Prioritize the community's best interests

## Getting Started

### Prerequisites

<!-- TODO: Update with actual prerequisites -->

- Git 2.30+
- Your preferred IDE with EditorConfig support
- Required runtime (Node.js/Python/Go/etc.)

### Development Setup

1. **Fork the repository**

   Click the "Fork" button on GitHub to create your own copy.

2. **Clone your fork**

   ```bash
   git clone https://github.com/YOUR_USERNAME/.0At0m.git
   cd .0At0m
   ```

3. **Add upstream remote**

   ```bash
   git remote add upstream https://github.com/discover-Austin/.0At0m.git
   ```

4. **Install dependencies**

   ```bash
   # TODO: Add installation command
   ```

5. **Set up pre-commit hooks**

   ```bash
   # TODO: Add pre-commit setup
   ```

6. **Verify setup**

   ```bash
   # Run tests to verify everything works
   # TODO: Add test command
   ```

## Making Changes

### Branch Naming Convention

Use descriptive branch names following this pattern:

```
<type>/<issue-number>-<short-description>
```

**Types:**
- `feature/` - New features
- `bugfix/` - Bug fixes
- `hotfix/` - Critical production fixes
- `docs/` - Documentation only
- `refactor/` - Code refactoring
- `test/` - Adding or updating tests
- `chore/` - Maintenance tasks

**Examples:**
```bash
feature/123-add-user-authentication
bugfix/456-fix-login-redirect
docs/789-update-api-documentation
```

### Commit Message Format

We follow [Conventional Commits](https://www.conventionalcommits.org/):

```
<type>(<scope>): <subject>

[optional body]

[optional footer(s)]
```

**Types:**
- `feat` - New feature
- `fix` - Bug fix
- `docs` - Documentation changes
- `style` - Code style changes (formatting, missing semicolons, etc.)
- `refactor` - Code changes that neither fix bugs nor add features
- `perf` - Performance improvements
- `test` - Adding or updating tests
- `build` - Build system or external dependencies
- `ci` - CI/CD configuration
- `chore` - Other changes that don't modify src or test files
- `revert` - Reverts a previous commit

**Examples:**
```
feat(auth): add OAuth2 support for GitHub login

Implements GitHub OAuth2 flow with proper token refresh.
Adds new environment variables for configuration.

Closes #123
```

```
fix(api): resolve race condition in user session handling

The session was being accessed before initialization in
concurrent requests. Added proper synchronization.

Fixes #456
```

### Work in Progress

For work in progress, use draft PRs or prefix commits with `WIP:`:

```
WIP: feat(auth): implementing OAuth2 flow
```

## Coding Standards

### General Guidelines

1. **Follow the style guide** - Use the configured linters and formatters
2. **Write self-documenting code** - Use clear names and structure
3. **Keep functions focused** - Single responsibility principle
4. **Limit function length** - Aim for < 50 lines
5. **Limit file length** - Aim for < 500 lines
6. **Avoid deep nesting** - Maximum 3-4 levels

### Code Quality Checklist

- [ ] Code follows project style guidelines
- [ ] Variable and function names are descriptive
- [ ] No commented-out code
- [ ] No hardcoded values (use constants/config)
- [ ] Error handling is appropriate
- [ ] No security vulnerabilities introduced
- [ ] Performance implications considered
- [ ] Backward compatibility maintained

### Documentation

- Add JSDoc/docstrings for public APIs
- Update README if adding new features
- Add inline comments for complex logic only
- Keep documentation up to date

### Security

- Never commit secrets or credentials
- Use environment variables for configuration
- Validate and sanitize all inputs
- Follow OWASP guidelines
- Report security issues privately (see SECURITY.md)

## Testing Requirements

### Test Coverage

- **Minimum coverage**: 80%
- **Target coverage**: 90%
- All new code must include tests
- Bug fixes must include regression tests

### Test Types

1. **Unit Tests** - Test individual functions/methods
2. **Integration Tests** - Test component interactions
3. **E2E Tests** - Test user workflows (for critical paths)

### Running Tests

```bash
# Run all tests
# TODO: Add command

# Run with coverage
# TODO: Add command

# Run specific test file
# TODO: Add command

# Run tests in watch mode
# TODO: Add command
```

### Test Guidelines

- Use descriptive test names: `test_[unit]_[scenario]_[expected_result]`
- Follow AAA pattern: Arrange, Act, Assert
- Tests must be independent and idempotent
- Mock external dependencies
- Use fixtures for test data

## Submitting Changes

### Pull Request Process

1. **Update your fork**

   ```bash
   git fetch upstream
   git checkout main
   git merge upstream/main
   ```

2. **Create a feature branch**

   ```bash
   git checkout -b feature/123-my-feature
   ```

3. **Make your changes**

   - Write code
   - Add tests
   - Update documentation

4. **Run checks locally**

   ```bash
   # TODO: Add lint command
   # TODO: Add test command
   # TODO: Add build command
   ```

5. **Commit your changes**

   ```bash
   git add .
   git commit -m "feat(scope): add new feature"
   ```

6. **Push to your fork**

   ```bash
   git push origin feature/123-my-feature
   ```

7. **Create a Pull Request**

   - Use the PR template
   - Link related issues
   - Add appropriate labels
   - Request reviewers

### Pull Request Template

```markdown
## Summary
Brief description of changes

## Related Issues
Fixes #123

## Type of Change
- [ ] Bug fix
- [ ] New feature
- [ ] Breaking change
- [ ] Documentation update

## Checklist
- [ ] Tests pass locally
- [ ] Code follows style guidelines
- [ ] Documentation updated
- [ ] No secrets committed

## Screenshots (if applicable)
```

## Review Process

### For Authors

- Respond to feedback promptly
- Be open to suggestions
- Explain your reasoning when disagreeing
- Keep PR scope focused
- Update based on feedback

### For Reviewers

- Be constructive and respectful
- Explain the "why" behind suggestions
- Approve or request changes clearly
- Review within 48 hours when possible
- Use conventional review comments:
  - `nit:` - Minor suggestion, not blocking
  - `suggestion:` - Improvement idea
  - `question:` - Clarification needed
  - `issue:` - Problem that needs addressing

### Merge Requirements

- [ ] All CI checks pass
- [ ] At least 1 approving review
- [ ] No unresolved conversations
- [ ] Branch is up to date with main
- [ ] Squash commits if requested

## Release Process

<!-- TODO: Document release process once established -->

Releases are managed by maintainers. Contributors don't need to worry about versioning.

### Versioning

This project follows [Semantic Versioning](https://semver.org/):
- **MAJOR**: Breaking changes
- **MINOR**: New features (backward compatible)
- **PATCH**: Bug fixes (backward compatible)

## Getting Help

- **Questions**: Open a [Discussion](https://github.com/discover-Austin/.0At0m/discussions)
- **Bugs**: Open an [Issue](https://github.com/discover-Austin/.0At0m/issues)
- **Security**: See [SECURITY.md](SECURITY.md)

## Recognition

Contributors are recognized in:
- The project README
- Release notes
- Our Contributors page

Thank you for contributing!

---

*Last updated: 2025-12-06*
